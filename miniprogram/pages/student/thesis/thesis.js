const { get, post } = require('../../../utils/request');
const { getStatusText, getStatusClass, formatTime } = require('../../../utils/util');

Page({
  data: {
    theses: [],
    showForm: false,
    form: { title: '' },
    loading: false
  },

  onLoad() {
    this.loadTheses();
  },

  loadTheses() {
    this.setData({ loading: true });
    get('/api/student/thesis/my').then(data => {
      const list = (data || []).map(item => ({
        ...item,
        statusText: getStatusText(item.status),
        statusClass: getStatusClass(item.status),
        createTimeText: formatTime(item.createTime)
      }));
      this.setData({ theses: list, loading: false });
    });
  },

  toggleForm() {
    this.setData({ showForm: !this.data.showForm });
  },

  onTitleInput(e) {
    this.setData({ 'form.title': e.detail.value });
  },

  chooseFile() {
    wx.chooseMessageFile({
      count: 1,
      type: 'file',
      extension: ['.doc', '.docx', '.pdf'],
      success: (res) => {
        const file = res.tempFiles[0];
        wx.showLoading({ title: '上传中...' });
        wx.uploadFile({
          url: getApp().globalData.baseUrl + '/api/file/upload',
          filePath: file.path,
          name: 'file',
          header: { 'Authorization': 'Bearer ' + getApp().globalData.token },
          success: (uploadRes) => {
            wx.hideLoading();
            const data = JSON.parse(uploadRes.data);
            if (data.code === 200) {
              this.setData({ 'form.fileUrl': data.data });
              wx.showToast({ title: '上传成功', icon: 'success' });
            }
          },
          fail: () => {
            wx.hideLoading();
            wx.showToast({ title: '上传失败', icon: 'none' });
          }
        });
      }
    });
  },

  submit() {
    const { title, fileUrl } = this.data.form;
    if (!title) {
      wx.showToast({ title: '请填写论文题目', icon: 'none' });
      return;
    }
    post('/api/student/thesis/upload', this.data.form).then(() => {
      wx.showToast({ title: '提交成功', icon: 'success' });
      this.setData({ showForm: false, form: { title: '' } });
      this.loadTheses();
    });
  }
});
