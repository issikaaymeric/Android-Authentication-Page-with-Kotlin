const express  = require('express')
const router   = express.Router()
const bcrypt   = require('bcryptjs')
const jwt      = require('jsonwebtoken')
const User     = require('../models/User')

// REGISTER
router.post('/register', async (req, res) => {
  try {
    const { fullName, username, phone, email, password } = req.body

    const existingUser = await User.findOne({ email })
    if (existingUser)
      return res.status(400).json({ message: 'Email already in use' })

    const hashed = await bcrypt.hash(password, 10)
    const user = new User({ fullName, username, phone, email, password: hashed })
    await user.save()

    res.status(201).json({ message: 'Account created successfully' })
  } catch (err) {
    res.status(500).json({ message: 'Server error' })
  }
})

// LOGIN
router.post('/login', async (req, res) => {
  try {
    const { email, password } = req.body

    const user = await User.findOne({ email })
    if (!user)
      return res.status(400).json({ message: 'Invalid email or password' })

    const match = await bcrypt.compare(password, user.password)
    if (!match)
      return res.status(400).json({ message: 'Invalid email or password' })

    const token = jwt.sign({ id: user._id }, process.env.JWT_SECRET, { expiresIn: '7d' })

    res.json({ token, user: { id: user._id, fullName: user.fullName, email: user.email } })
  } catch (err) {
    res.status(500).json({ message: 'Server error' })
  }
})

module.exports = router