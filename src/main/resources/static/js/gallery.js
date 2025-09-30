// Gallery JavaScript for Site Detail Pages
// Handles image lightbox and gallery interactions

document.addEventListener('DOMContentLoaded', function() {
    
    // Create lightbox overlay
    const createLightbox = () => {
        const lightbox = document.createElement('div');
        lightbox.className = 'lightbox';
        lightbox.style.cssText = `
            display: none;
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0, 0, 0, 0.95);
            z-index: 10000;
            justify-content: center;
            align-items: center;
        `;
        
        const lightboxContent = document.createElement('div');
        lightboxContent.className = 'lightbox-content';
        lightboxContent.style.cssText = `
            max-width: 90%;
            max-height: 90%;
            position: relative;
        `;
        
        const lightboxImage = document.createElement('img');
        lightboxImage.className = 'lightbox-image';
        lightboxImage.style.cssText = `
            max-width: 100%;
            max-height: 90vh;
            object-fit: contain;
            border-radius: 8px;
            box-shadow: 0 8px 32px rgba(0,0,0,0.5);
        `;
        
        const closeButton = document.createElement('button');
        closeButton.innerHTML = '×';
        closeButton.className = 'lightbox-close';
        closeButton.style.cssText = `
            position: absolute;
            top: -40px;
            right: -40px;
            width: 50px;
            height: 50px;
            background: white;
            border: none;
            border-radius: 50%;
            font-size: 36px;
            line-height: 1;
            cursor: pointer;
            color: #333;
            transition: all 0.3s ease;
        `;
        
        closeButton.addEventListener('mouseenter', function() {
            this.style.background = '#8B4513';
            this.style.color = 'white';
            this.style.transform = 'scale(1.1)';
        });
        
        closeButton.addEventListener('mouseleave', function() {
            this.style.background = 'white';
            this.style.color = '#333';
            this.style.transform = 'scale(1)';
        });
        
        const prevButton = document.createElement('button');
        prevButton.innerHTML = '←';
        prevButton.className = 'lightbox-prev';
        prevButton.style.cssText = `
            position: absolute;
            left: 20px;
            top: 50%;
            transform: translateY(-50%);
            width: 50px;
            height: 50px;
            background: rgba(255,255,255,0.9);
            border: none;
            border-radius: 50%;
            font-size: 24px;
            cursor: pointer;
            transition: all 0.3s ease;
        `;
        
        const nextButton = document.createElement('button');
        nextButton.innerHTML = '→';
        nextButton.className = 'lightbox-next';
        nextButton.style.cssText = `
            position: absolute;
            right: 20px;
            top: 50%;
            transform: translateY(-50%);
            width: 50px;
            height: 50px;
            background: rgba(255,255,255,0.9);
            border: none;
            border-radius: 50%;
            font-size: 24px;
            cursor: pointer;
            transition: all 0.3s ease;
        `;
        
        [prevButton, nextButton].forEach(btn => {
            btn.addEventListener('mouseenter', function() {
                this.style.background = '#8B4513';
                this.style.color = 'white';
            });
            btn.addEventListener('mouseleave', function() {
                this.style.background = 'rgba(255,255,255,0.9)';
                this.style.color = '#333';
            });
        });
        
        lightboxContent.appendChild(lightboxImage);
        lightboxContent.appendChild(closeButton);
        lightbox.appendChild(lightboxContent);
        lightbox.appendChild(prevButton);
        lightbox.appendChild(nextButton);
        document.body.appendChild(lightbox);
        
        return {
            lightbox,
            lightboxImage,
            closeButton,
            prevButton,
            nextButton
        };
    };
    
    // Initialize lightbox
    const { lightbox, lightboxImage, closeButton, prevButton, nextButton } = createLightbox();
    let currentImageIndex = 0;
    let galleryImages = [];
    
    // Get all gallery images
    const initGallery = () => {
        const galleryItems = document.querySelectorAll('.gallery-image, .site-image img');
        galleryImages = Array.from(galleryItems);
        
        galleryItems.forEach((img, index) => {
            img.style.cursor = 'pointer';
            img.addEventListener('click', function() {
                openLightbox(index);
            });
        });
    };
    
    // Open lightbox
    const openLightbox = (index) => {
        currentImageIndex = index;
        lightboxImage.src = galleryImages[currentImageIndex].src;
        lightbox.style.display = 'flex';
        document.body.style.overflow = 'hidden';
        
        // Fade in animation
        setTimeout(() => {
            lightbox.style.opacity = '1';
        }, 10);
        
        // Hide prev/next buttons if only one image
        if (galleryImages.length <= 1) {
            prevButton.style.display = 'none';
            nextButton.style.display = 'none';
        } else {
            prevButton.style.display = 'block';
            nextButton.style.display = 'block';
        }
    };
    
    // Close lightbox
    const closeLightbox = () => {
        lightbox.style.opacity = '0';
        setTimeout(() => {
            lightbox.style.display = 'none';
            document.body.style.overflow = '';
        }, 300);
    };
    
    // Navigate to previous image
    const showPrevImage = () => {
        currentImageIndex = (currentImageIndex - 1 + galleryImages.length) % galleryImages.length;
        lightboxImage.style.opacity = '0';
        setTimeout(() => {
            lightboxImage.src = galleryImages[currentImageIndex].src;
            lightboxImage.style.opacity = '1';
        }, 200);
    };
    
    // Navigate to next image
    const showNextImage = () => {
        currentImageIndex = (currentImageIndex + 1) % galleryImages.length;
        lightboxImage.style.opacity = '0';
        setTimeout(() => {
            lightboxImage.src = galleryImages[currentImageIndex].src;
            lightboxImage.style.opacity = '1';
        }, 200);
    };
    
    // Event listeners
    closeButton.addEventListener('click', closeLightbox);
    prevButton.addEventListener('click', showPrevImage);
    nextButton.addEventListener('click', showNextImage);
    
    // Close on background click
    lightbox.addEventListener('click', function(e) {
        if (e.target === lightbox) {
            closeLightbox();
        }
    });
    
    // Keyboard navigation
    document.addEventListener('keydown', function(e) {
        if (lightbox.style.display === 'flex') {
            if (e.key === 'Escape') {
                closeLightbox();
            } else if (e.key === 'ArrowLeft') {
                showPrevImage();
            } else if (e.key === 'ArrowRight') {
                showNextImage();
            }
        }
    });
    
    // Image transitions
    lightboxImage.style.transition = 'opacity 0.3s ease';
    
    // Initialize
    initGallery();
    
    // Image hover effects for gallery items
    const enhanceGalleryItems = () => {
        const galleryItems = document.querySelectorAll('.gallery-item');
        
        galleryItems.forEach(item => {
            item.addEventListener('mouseenter', function() {
                this.style.transform = 'scale(1.05)';
            });
            
            item.addEventListener('mouseleave', function() {
                this.style.transform = 'scale(1)';
            });
        });
    };
    
    enhanceGalleryItems();
    
    // Lazy load gallery images
    if ('IntersectionObserver' in window) {
        const imageObserver = new IntersectionObserver((entries) => {
            entries.forEach(entry => {
                if (entry.isIntersecting) {
                    const img = entry.target;
                    if (img.dataset.src) {
                        img.src = img.dataset.src;
                        img.removeAttribute('data-src');
                        img.classList.add('loaded');
                    }
                    imageObserver.unobserve(img);
                }
            });
        }, {
            rootMargin: '50px'
        });
        
        document.querySelectorAll('.gallery-image[data-src]').forEach(img => {
            imageObserver.observe(img);
        });
    }
});

// Utility: Create image zoom on hover
function addImageZoom(selector) {
    const images = document.querySelectorAll(selector);
    
    images.forEach(img => {
        img.style.transition = 'transform 0.3s ease';
        
        img.addEventListener('mouseenter', function() {
            this.style.transform = 'scale(1.1)';
        });
        
        img.addEventListener('mouseleave', function() {
            this.style.transform = 'scale(1)';
        });
    });
}
