const { get, post } = require('../../../utils/request');
const { getStatusText, getStatusClass } = require('../../../utils/util');

Page({
  data: {
    midterms: [],
    showForm: false,
    form: { progress: '', problem: '' },
    loading: false
  },

  onLoad() {
    this.loadMidterms();
  },

  loadMidterms() {
    this.setData({ loading: true });
    get('/api/student/midterm/my').then(data => {
      const list = (data || []).map(item => ({
        ...item,
        statusText: getStatusText(item.status),
        statusClass: getStatusClass(item.status)
      }));
      this.setData({ midterms: list, loading: false });
    });
  },

  toggleForm() {
    this.setData({ showForm: !this.data.showForm });
  },

  onProgressInput(e) {
    this.setData({ 'form.progress': e.detail.value });
  },

  onProblemInput(e) {
    this.setData({ 'form.problem': e.detail.value });
  },

  submit() {
    const { progress, problem } = this.data.form;
    if (!progress || !problem) {
      wx.showToast({ title: '请填写完整', icon: 'none' });
      return;
    }
    post('/api/student/midterm/submit', this.data.form).then(() => {
      wx.showToast({ title: '提交成功', icon: 'success' });
      this.setData({ showForm: false, form: { progress: '', problem: '' } });
      this.loadMidterms();
    });
  }
});
