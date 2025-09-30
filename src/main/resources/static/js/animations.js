// Animations JavaScript
// Handles scroll-based animations and reveal effects

document.addEventListener('DOMContentLoaded', function() {
    
    // Animate elements on scroll
    const animateOnScroll = () => {
        const elements = document.querySelectorAll('.fade-in-up, .slide-in-left, .slide-in-right');
        
        const observer = new IntersectionObserver((entries) => {
            entries.forEach(entry => {
                if (entry.isIntersecting) {
                    entry.target.style.opacity = '1';
                    entry.target.style.transform = 'translateY(0) translateX(0)';
                    
                    // Get delay attribute if it exists
                    const delay = entry.target.getAttribute('data-delay');
                    if (delay) {
                        entry.target.style.animationDelay = delay + 's';
                    }
                    
                    observer.unobserve(entry.target);
                }
            });
        }, {
            threshold: 0.1,
            rootMargin: '0px 0px -50px 0px'
        });
        
        elements.forEach(el => {
            // Set initial state
            el.style.opacity = '0';
            if (el.classList.contains('fade-in-up')) {
                el.style.transform = 'translateY(30px)';
            } else if (el.classList.contains('slide-in-left')) {
                el.style.transform = 'translateX(-50px)';
            } else if (el.classList.contains('slide-in-right')) {
                el.style.transform = 'translateX(50px)';
            }
            el.style.transition = 'opacity 0.8s ease-out, transform 0.8s ease-out';
            
            observer.observe(el);
        });
    };
    
    // Parallax effect for hero sections
    const parallaxEffect = () => {
        const parallaxElements = document.querySelectorAll('.hero, .parallax');
        
        window.addEventListener('scroll', () => {
            const scrolled = window.pageYOffset;
            
            parallaxElements.forEach(el => {
                const speed = el.dataset.speed || 0.5;
                el.style.transform = `translateY(${scrolled * speed}px)`;
            });
        });
    };
    
    // Stagger animation for multiple elements
    const staggerAnimation = (selector, delay = 100) => {
        const elements = document.querySelectorAll(selector);
        
        const observer = new IntersectionObserver((entries) => {
            entries.forEach((entry, index) => {
                if (entry.isIntersecting) {
                    setTimeout(() => {
                        entry.target.style.opacity = '1';
                        entry.target.style.transform = 'translateY(0) scale(1)';
                    }, index * delay);
                    observer.unobserve(entry.target);
                }
            });
        }, {
            threshold: 0.1
        });
        
        elements.forEach((el, index) => {
            el.style.opacity = '0';
            el.style.transform = 'translateY(20px) scale(0.95)';
            el.style.transition = 'all 0.6s ease-out';
            observer.observe(el);
        });
    };
    
    // Counting animation for statistics
    const animateValue = (element, start, end, duration) => {
        let startTimestamp = null;
        const step = (timestamp) => {
            if (!startTimestamp) startTimestamp = timestamp;
            const progress = Math.min((timestamp - startTimestamp) / duration, 1);
            const value = Math.floor(progress * (end - start) + start);
            element.textContent = value + (element.dataset.suffix || '');
            if (progress < 1) {
                window.requestAnimationFrame(step);
            }
        };
        window.requestAnimationFrame(step);
    };
    
    // Animate statistics on scroll
    const animateStats = () => {
        const statNumbers = document.querySelectorAll('.stat-number');
        
        if (statNumbers.length > 0) {
            const observer = new IntersectionObserver((entries) => {
                entries.forEach(entry => {
                    if (entry.isIntersecting) {
                        const target = entry.target;
                        const finalValue = parseInt(target.textContent);
                        if (!isNaN(finalValue)) {
                            target.textContent = '0';
                            animateValue(target, 0, finalValue, 2000);
                        }
                        observer.unobserve(target);
                    }
                });
            }, {
                threshold: 0.5
            });
            
            statNumbers.forEach(stat => observer.observe(stat));
        }
    };
    
    // Hover effect enhancement for cards
    const enhanceCardHovers = () => {
        const cards = document.querySelectorAll('.site-card, .fact-card, .stat-card');
        
        cards.forEach(card => {
            card.addEventListener('mouseenter', function() {
                this.style.transition = 'all 0.3s cubic-bezier(0.4, 0, 0.2, 1)';
            });
        });
    };
    
    // Timeline animations
    const animateTimeline = () => {
        const timelineItems = document.querySelectorAll('.timeline-item');
        
        if (timelineItems.length > 0) {
            const observer = new IntersectionObserver((entries) => {
                entries.forEach(entry => {
                    if (entry.isIntersecting) {
                        entry.target.style.opacity = '1';
                        entry.target.style.transform = 'translateY(0)';
                        
                        // Animate marker
                        const marker = entry.target.querySelector('.timeline-marker');
                        if (marker) {
                            marker.style.transform = 'translateX(-50%) scale(1)';
                        }
                        
                        observer.unobserve(entry.target);
                    }
                });
            }, {
                threshold: 0.2
            });
            
            timelineItems.forEach(item => {
                item.style.opacity = '0';
                item.style.transform = 'translateY(30px)';
                item.style.transition = 'all 0.6s ease-out';
                
                const marker = item.querySelector('.timeline-marker');
                if (marker) {
                    marker.style.transform = 'translateX(-50%) scale(0)';
                    marker.style.transition = 'transform 0.4s ease-out 0.2s';
                }
                
                observer.observe(item);
            });
        }
    };
    
    // Image fade-in on load
    const fadeInImages = () => {
        const images = document.querySelectorAll('img');
        
        images.forEach(img => {
            if (!img.complete) {
                img.style.opacity = '0';
                img.style.transition = 'opacity 0.5s ease-in';
                
                img.addEventListener('load', function() {
                    this.style.opacity = '1';
                });
            }
        });
    };
    
    // Initialize animations
    animateOnScroll();
    animateStats();
    enhanceCardHovers();
    animateTimeline();
    fadeInImages();
    
    // Stagger animations for specific elements
    staggerAnimation('.site-card', 100);
    staggerAnimation('.fact-card', 80);
    
    // Scroll progress indicator (optional)
    const createScrollProgress = () => {
        const progressBar = document.createElement('div');
        progressBar.className = 'scroll-progress';
        progressBar.style.cssText = `
            position: fixed;
            top: 0;
            left: 0;
            height: 4px;
            background: linear-gradient(to right, var(--primary-color), var(--gold-accent));
            width: 0%;
            z-index: 9999;
            transition: width 0.2s ease-out;
        `;
        document.body.appendChild(progressBar);
        
        window.addEventListener('scroll', () => {
            const windowHeight = document.documentElement.scrollHeight - document.documentElement.clientHeight;
            const scrolled = (window.scrollY / windowHeight) * 100;
            progressBar.style.width = scrolled + '%';
        });
    };
    
    createScrollProgress();
});

// Utility: Add smooth reveal animation to any element
function addRevealAnimation(selector, options = {}) {
    const {
        threshold = 0.1,
        rootMargin = '0px',
        animationClass = 'revealed'
    } = options;
    
    const elements = document.querySelectorAll(selector);
    
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add(animationClass);
                observer.unobserve(entry.target);
            }
        });
    }, { threshold, rootMargin });
    
    elements.forEach(el => observer.observe(el));
}
