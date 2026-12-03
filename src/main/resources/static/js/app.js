// 粉色音乐管理系统 - 交互增强
document.addEventListener('DOMContentLoaded', function() {
    console.log('🎵 我的音乐管理系统已加载');

    // 添加可爱的加载动画
    const cards = document.querySelectorAll('.card');
    cards.forEach((card, index) => {
        card.style.animationDelay = `${index * 0.1}s`;
    });

    // 为表单添加交互效果
    const formInputs = document.querySelectorAll('input, select, textarea');
    formInputs.forEach(input => {
        // 添加焦点效果
        input.addEventListener('focus', function() {
            this.parentElement.classList.add('focused');
        });

        input.addEventListener('blur', function() {
            this.parentElement.classList.remove('focused');
        });

        // 添加输入验证提示
        input.addEventListener('input', function() {
            if (this.value.trim() !== '') {
                this.classList.add('has-value');
            } else {
                this.classList.remove('has-value');
            }
        });
    });

    // 为音乐卡片添加点击效果
    const musicItems = document.querySelectorAll('.music-item');
    musicItems.forEach(item => {
        item.addEventListener('click', function(e) {
            if (!e.target.closest('.music-actions')) {
                this.classList.toggle('expanded');
            }
        });
    });

    // 添加评分星标的交互
    const ratingSelect = document.getElementById('rating');
    if (ratingSelect) {
        ratingSelect.addEventListener('change', function() {
            const ratingStars = document.querySelectorAll('.rating-preview i');
            if (ratingStars.length > 0) {
                const rating = parseInt(this.value) || 0;
                ratingStars.forEach((star, index) => {
                    if (index < rating) {
                        star.classList.add('active');
                    } else {
                        star.classList.remove('active');
                    }
                });
            }
        });

        // 创建评分预览
        const ratingContainer = ratingSelect.parentElement;
        const ratingPreview = document.createElement('div');
        ratingPreview.className = 'rating-preview';
        ratingPreview.innerHTML = `
            <div style="display: flex; gap: 5px; margin-top: 5px;">
                ${Array(5).fill('<i class="fas fa-star"></i>').join('')}
            </div>
        `;
        ratingContainer.appendChild(ratingPreview);
    }

    // 搜索框自动聚焦
    const searchInput = document.querySelector('input[name="query"]');
    if (searchInput) {
        setTimeout(() => {
            searchInput.focus();
        }, 500);
    }

    // 添加可爱的提示消息
    function showMessage(message, type = 'info') {
        const messageDiv = document.createElement('div');
        messageDiv.className = `message ${type}`;
        messageDiv.innerHTML = `
            <i class="fas fa-${type === 'success' ? 'check-circle' : 'info-circle'}"></i>
            <span>${message}</span>
            <button onclick="this.parentElement.remove()">
                <i class="fas fa-times"></i>
            </button>
        `;
        messageDiv.style.cssText = `
            position: fixed;
            top: 20px;
            right: 20px;
            background: ${type === 'success' ? '#4CAF50' : '#2196F3'};
            color: white;
            padding: 15px 20px;
            border-radius: 10px;
            display: flex;
            align-items: center;
            gap: 10px;
            z-index: 1000;
            animation: slideIn 0.3s ease-out;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        `;

        document.body.appendChild(messageDiv);

        setTimeout(() => {
            messageDiv.style.animation = 'slideOut 0.3s ease-out';
            setTimeout(() => messageDiv.remove(), 300);
        }, 3000);
    }

    // 检查URL参数显示消息
    const urlParams = new URLSearchParams(window.location.search);
    if (urlParams.get('success')) {
        showMessage('操作成功！🎉', 'success');
    }

    // 添加CSS动画
    const style = document.createElement('style');
    style.textContent = `
        @keyframes slideIn {
            from { transform: translateX(100%); opacity: 0; }
            to { transform: translateX(0); opacity: 1; }
        }
        @keyframes slideOut {
            from { transform: translateX(0); opacity: 1; }
            to { transform: translateX(100%); opacity: 0; }
        }
        .music-item.expanded {
            transform: scale(1.02) !important;
            box-shadow: 0 15px 35px rgba(255, 105, 180, 0.2) !important;
        }
        .form-group.focused label {
            color: #ff1493;
            transform: scale(1.05);
        }
        .has-value {
            background: linear-gradient(135deg, #fff0f5 0%, #fffaf0 100%);
        }
    `;
    document.head.appendChild(style);

    // 时长格式化函数
    function formatDuration(seconds) {
        if (!seconds) return '';
        const mins = Math.floor(seconds / 60);
        const secs = seconds % 60;
        return `${mins}:${secs.toString().padStart(2, '0')}`;
    }

    // 格式化所有时长显示
    document.querySelectorAll('.duration-seconds').forEach(el => {
        const seconds = parseInt(el.textContent);
        if (!isNaN(seconds)) {
            el.textContent = formatDuration(seconds);
        }
    });
});