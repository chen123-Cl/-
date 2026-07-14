const { get, post, put, del } = require('../../../utils/request');
const { getRoleText } = require('../../../utils/util');

Page({
  data: {
    users: [],
    loading: false,
    showForm: false,
    form: { username: '', name: '', role: 2, phone: '' }
  },

  onLoad() {
    this.loadUsers();
  },

  loadUsers() {
    this.setData({ loading: true });
    get('/api/admin/user/list').then(data => {
      const list = (data.list || []).map(item => ({
        ...item,
        roleText: getRoleText(item.role)
      }));
      this.setData({ users: list, loading: false });
    });
  },

  toggleForm() {
    this.setData({ showForm: !this.data.showForm });
  },

  onInput(e) {
    const field = e.currentTarget.dataset.field;
    this.setData({ [`form.${field}`]: e.detail.value });
  },

  onRoleChange(e) {
    this.setData({ 'form.role': e.detail.value });
  },

  submit() {
    const { username, name } = this.data.form;
    if (!username || !name) {
      wx.showToast({ title: '请填写完整', icon: 'none' });
      return;
    }
    post('/api/admin/user/add', this.data.form).then(() => {
      wx.showToast({ title: '添加成功', icon: 'success' });
      this.setData({ showForm: false, form: { username: '', name: '', role: 2, phone: '' } });
      this.loadUsers();
    });
  },

  deleteUser(e) {
    const id = e.currentTarget.dataset.id;
    wx.showModal({
      title: '提示',
      content: '确定要删除该用户吗？',
      success: (res) => {
        if (res.confirm) {
          del(`/api/admin/user/delete/${id}`).then(() => {
            wx.showToast({ title: '删除成功', icon: 'success' });
            this.loadUsers();
          });
        }
      }
    });
  }
});
