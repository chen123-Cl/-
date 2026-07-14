const app = getApp();
const { post } = require('../../utils/request');

Page({
  data: {
    username: '',
    password: ''
  },

  onLoad() {
    if (app.globalData.token) {
      this.goToIndex();
    }
  },

  onUsernameInput(e) {
    this.setData({ username: e.detail.value });
  },

  onPasswordInput(e) {
    this.setData({ password: e.detail.value });
  },

  accountLogin() {
    const { username, password } = this.data;
    if (!username || !password) {
      wx.showToast({ title: '请输入用户名和密码', icon: 'none' });
      return;
    }
    wx.showLoading({ title: '登录中...' });
    post('/api/auth/account-login', { username, password }).then(data => {
      wx.hideLoading();
      app.globalData.token = data.token;
      app.globalData.userInfo = data.user;
      app.globalData.role = data.user.role;
      wx.setStorageSync('token', data.token);
      wx.setStorageSync('userInfo', data.user);
      wx.setStorageSync('role', data.user.role);
      this.goToIndex();
    }).catch(() => {
      wx.hideLoading();
    });
  },

  goToIndex() {
    wx.redirectTo({ url: '/pages/index/index' });
  }
});
