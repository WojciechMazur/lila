package lila.common

import cats.Functor

package object paginator {

  implicit val LilaPaginatorFunctor: cats.Functor[lila.common.paginator.Paginator] = new Functor[Paginator] {
    def map[A, B](p: Paginator[A])(f: A => B) =
      new Paginator(
        currentPage = p.currentPage,
        maxPerPage = p.maxPerPage,
        currentPageResults = p.currentPageResults map f,
        nbResults = p.nbResults
      )
  }
}
