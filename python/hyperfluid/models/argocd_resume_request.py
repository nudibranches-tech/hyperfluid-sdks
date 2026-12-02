# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdResumeRequest(BaseModel):
    """Turns auto-sync back on."""

    restore_original_revision: bool | None = None
    """Also put back the revision Hyperfluid replaced, in the same change.
    Refused when Hyperfluid holds no revision change on the application, or
    when the application tracks something Hyperfluid did not write."""


class ArgocdResumeRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`ArgocdResumeRequest` as a dict, keyed by its JSON names: methods take either."""

    restore_original_revision: bool
    """Also put back the revision Hyperfluid replaced, in the same change.
    Refused when Hyperfluid holds no revision change on the application, or
    when the application tracks something Hyperfluid did not write."""
