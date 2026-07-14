const { get, post } = require('../../../utils/request');
const { getStatusText, getStatusClass } = require('../../../utils/util');

Page({
  data: {
    proposals: [],
    showForm: false,
    form: { title: '', content: '' },
    loading: false
  },

  onLoad() {
    this.loadProposals();
  },

  loadProposals() {
    this.setData({ loading: true });
    get('/api/student/proposal/my').then(data => {
      const list = (data || []).map(item => ({
        ...item,
        statusText: getStatusText(item.status),
        statusClass: getStatusClass(item.status)
      }));
      this.setData({ proposals: list, loading: false });
    });
  },

  toggleForm() {
    this.setData({ showForm: !this.data.showForm });
  },

  onTitleInput(e) {
    this.setData({ 'form.title': e.detail.value });
  },

  onContentInput(e) {
    this.setData({ 'form.content': e.detail.value });
  },

  submit() {
    const { title, content } = this.data.form;
    if (!title || !content) {
      wx.showToast({ title: '请填写完整', icon: 'none' });
      return;
    }
    post('/api/student/proposal/submit', this.data.form).then(() => {
      wx.showToast({ title: '提交成功', icon: 'success' });
      this.setData({ showForm: false, form: { title: '', content: '' } });
      this.loadProposals();
    });
  }
});
