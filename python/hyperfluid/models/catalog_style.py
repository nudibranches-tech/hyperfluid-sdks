# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .contrast_pair import ContrastPair
    from .contrast_report import ContrastReport
    from .font_option import FontOption
    from .style_defaults import StyleDefaults
    from .style_draft import StyleDraft
    from .style_editors import StyleEditors
    from .style_version_summary import StyleVersionSummary


@dataclasses.dataclass(kw_only=True)
class CatalogStyle(BaseModel):
    """The Style of a catalog. `revision` 0 means no row yet: the first write creates it."""

    can_edit_style: bool

    can_name_editors: bool

    contrast: ContrastReport

    contrast_pairs: list[ContrastPair]

    defaults: StyleDefaults

    editors: StyleEditors

    fonts: list[FontOption]

    revision: int

    draft: StyleDraft | None = None

    published: StyleVersionSummary | None = None
