# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_tree_file import CodeTreeFile


@dataclasses.dataclass(kw_only=True)
class CodeTree(BaseModel):
    """The files of a product's directory at a commit."""

    files: list[CodeTreeFile]
    """In path order."""

    rev: str
    """What was asked: a branch or a commit."""

    root: str

    sha: str
    """The commit it named."""
