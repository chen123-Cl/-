const app = getApp();

const request = (url, method, data) => {
  const fullUrl = app.globalData.baseUrl + url;
  console.log('[Request]', method, fullUrl, data);

  return new Promise((resolve, reject) => {
    wx.request({
      url: fullUrl,
      method: method || 'GET',
      data: data,
      header: {
        'Content-Type': 'application/json',
        'Authorization': 'Bearer ' + (app.globalData.token || '')
      },
      success: (res) => {
        console.log('[Response]', res.statusCode, res.data);
        if (res.statusCode === 401) {
          wx.removeStorageSync('token');
          wx.removeStorageSync('userInfo');
          wx.removeStorageSync('role');
          wx.redirectTo({ url: '/pages/login/login' });
          reject(new Error('未登录'));
          return;
        }
        if (res.data && res.data.code === 200) {
          resolve(res.data.data);
        } else {
          wx.showToast({ title: res.data.msg || '请求失败', icon: 'none' });
          reject(new Error(res.data.msg));
        }
      },
      fail: (err) => {
        console.error('[Request Fail]', err);
        wx.showToast({ title: '网络异常: ' + (err.errMsg || ''), icon: 'none' });
        reject(err);
      }
    });
  });
};

const get = (url, data) => request(url, 'GET', data);
const post = (url, data) => request(url, 'POST', data);
const put = (url, data) => request(url, 'PUT', data);
const del = (url, data) => request(url, 'DELETE', data);

module.exports = { request, get, post, put, del };
