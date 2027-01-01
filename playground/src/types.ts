export interface Paper {
  id: string;
  title: string;
  abstract: string;
  tags: string[];
  /** YYYY-MM-DD */
  date: string;
  source: string;
}
