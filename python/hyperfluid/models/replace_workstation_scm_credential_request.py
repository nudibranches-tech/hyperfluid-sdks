# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ReplaceWorkstationScmCredentialRequest(BaseModel):
    """The `ReplaceWorkstationScmCredentialRequest` object."""

    scm_secret_id: UUID


class ReplaceWorkstationScmCredentialRequestParam(t.TypedDict):
    """The JSON of :class:`ReplaceWorkstationScmCredentialRequest` as a dict, keyed by its JSON names: methods take either."""

    scm_secret_id: UUID
