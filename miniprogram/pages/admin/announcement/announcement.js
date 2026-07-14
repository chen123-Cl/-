const { get, post, del } = require('../../../utils/request');
const { formatTime } = require('../../../utils/util');

Page({
  data: {
    list: [],
    showForm: false,
    form: { title: '', content: '', targetRole: null },
    loading: false
  },

  onLoad() {
    this.loadList();
  },

  loadList() {
    this.setData({ loading: true });
    get('/api/admin/announcement/list').then(data => {
      const list = (data || []).map(item => ({
        ...item,
        createTimeText: formatTime(item.createTime)
      }));
      this.setData({ list, loading: false });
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
    const { title, content } = this.data.form;
    if (!title || !content) {
      wx.showToast({ title: '请填写完整', icon: 'none' });
      return;
    }
    post('/api/admin/announcement/add', this.data.form).then(() => {
      wx.showToast({ title: '发布成功', icon: 'success' });
      this.setData({ showForm: false, form: { title: '', content: '', targetRole: null } });
      this.loadList();
    });
  },

  deleteItem(e) {
    const id = e.currentTarget.dataset.id;
    del(`/api/admin/announcement/delete/${id}`).then(() => {
      wx.showToast({ title: '删除成功', icon: 'success' });
      this.loadList();
    });
  }
});
