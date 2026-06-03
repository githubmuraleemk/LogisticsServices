import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MasterService, Article } from '../../../core/services/master.service';

@Component({
  selector: 'app-article-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './article-list.component.html',
  styleUrls: ['./article-list.component.css'],
})
export class ArticleListComponent implements OnInit {
  articles: Article[] = [];
  filteredArticles: Article[] = [];

  loading = false;
  editMode = false;

  selectedArticle: Article = {} as Article;

  search = {
    name: '',
    description: '',
  };

  constructor(private service: MasterService) {}

  ngOnInit() {
    this.loadArticles();
  }

  loadArticles() {
    this.loading = true;

    this.service.getAllArticles().subscribe({
      next: (res) => {
        this.articles = res;
        this.filteredArticles = res;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }

  applyFilter() {
    this.filteredArticles = this.articles.filter(
      (a) =>
        (!this.search.name ||
          a.articleName
            ?.toLowerCase()
            .includes(this.search.name.toLowerCase())) &&
        (!this.search.description ||
          a.description
            ?.toLowerCase()
            .includes(this.search.description.toLowerCase())),
    );
  }

  edit(article: Article) {
    this.selectedArticle = { ...article };
    this.editMode = true;
  }

  closeModal() {
    this.editMode = false;
    this.selectedArticle = {} as Article;
  }

  update() {
    if (!confirm('Update this article?')) return;

    this.service
      .updateArticle(this.selectedArticle.articleId!, this.selectedArticle)
      .subscribe(() => {
        alert('Updated successfully');
        this.closeModal();
        this.loadArticles();
      });
  }

  delete(article: Article) {
    if (!confirm('Delete this article?')) return;

    this.service.deleteArticle(article.articleId!).subscribe(() => {
      alert('Deleted successfully');
      this.loadArticles();
    });
  }

  deleteFromEdit() {
    this.delete(this.selectedArticle);
    this.closeModal();
  }

  reset() {
    this.edit(this.selectedArticle);
  }

  // ➕ Add New
  /*
  addNew() {
    this.selectedArticle = {
      articleName: '',
      description: '',
    };
    this.editMode = true;
  }
    */

  addNew() {
    this.selectedArticle = {} as any;
    this.editMode = true;
  }

  save() {
    if (!this.selectedArticle.articleName?.trim()) {
      alert('Article name is required');
      return;
    }

    // 👉 EDIT
    if (this.selectedArticle.articleId) {
      if (!confirm('Update this article?')) return;

      this.service
        .updateArticle(this.selectedArticle.articleId, this.selectedArticle)
        .subscribe(() => {
          alert('Updated successfully');
          this.closeModal();
          this.loadArticles();
        });
    }
    // 👉 CREATE
    else {
      this.service.createArticle(this.selectedArticle).subscribe(() => {
        alert('Created successfully');
        this.closeModal();
        this.loadArticles();
      });
    }
  }
}
