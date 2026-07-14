App({
  onLaunch: function() {
    const token = wx.getStorageSync('token');
    if (token) {
      this.globalData.token = token;
      this.globalData.userInfo = wx.getStorageSync('userInfo');
      this.globalData.role = wx.getStorageSync('role');
    }
  },
  globalData: {
    token: '',
    userInfo: null,
    role: -1,
    baseUrl: 'http://127.0.0.1:8080'
  }
});
