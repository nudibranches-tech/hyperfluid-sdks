# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .off_peak_mode import OffPeakMode, OffPeakModeLiteral


@dataclasses.dataclass(kw_only=True)
class SetPipelineOffPeakRequest(BaseModel):
    """Request body for PUT /organizations/{org_id}/pipelines/{pipeline_id}/off-peak"""

    off_peak: OffPeakMode | OffPeakModeLiteral | None | Unset = UNSET


class SetPipelineOffPeakRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`SetPipelineOffPeakRequest` as a dict, keyed by its JSON names: methods take either."""

    off_peak: OffPeakMode | OffPeakModeLiteral | None
