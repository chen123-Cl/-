const { get, post } = require('../../../utils/request');
const { getStatusText, getStatusClass } = require('../../../utils/util');

Page({
  data: {
    topics: [],
    showForm: false,
    form: { title: '', description: '', requirements: '', maxStudents: 1 },
    loading: false
  },

  onLoad() {
    this.loadTopics();
  },

  loadTopics() {
    this.setData({ loading: true });
    get('/api/teacher/topic/list').then(data => {
      const list = (data || []).map(item => ({
        ...item,
        statusText: getStatusText(item.status),
        statusClass: getStatusClass(item.status)
      }));
      this.setData({ topics: list, loading: false });
    });
  },

  toggleForm() {
    this.setData({ showForm: !this.data.showForm });
  },

  onInput(e) {
    const field = e.currentTarget.dataset.field;
    this.setData({ [`form.${field}`]: e.detail.value });
  },

  submit() {
    const { title, description } = this.data.form;
    if (!title || !description) {
      wx.showToast({ title: '请填写完整', icon: 'none' });
      return;
    }
    post('/api/teacher/topic/add', this.data.form).then(() => {
      wx.showToast({ title: '出题成功', icon: 'success' });
      this.setData({ showForm: false, form: { title: '', description: '', requirements: '', maxStudents: 1 } });
      this.loadTopics();
    });
  },

  goToStudents(e) {
    const id = e.currentTarget.dataset.id;
    wx.navigateTo({ url: `/pages/teacher/topic-students/topic-students?topicId=${id}` });
  }
});
