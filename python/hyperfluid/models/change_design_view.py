# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_ref import ChangeRef
    from .design_diff_row import DesignDiffRow
    from .design_screen_ref import DesignScreenRef
    from .design_side import DesignSide


@dataclasses.dataclass(kw_only=True)
class ChangeDesignView(BaseModel):
    """Change › Design (`GET …/changes/{id}/design`)."""

    after: DesignSide

    before: DesignSide

    change: ChangeRef

    rows: list[DesignDiffRow]

    screens: list[DesignScreenRef]
