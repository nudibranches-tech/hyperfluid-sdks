# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .credential_location import CredentialLocation


@dataclasses.dataclass(kw_only=True)
class PipelineFieldReferenceCredentialVariant(BaseModel):
    """A credential the row is *about* but must never carry: where it lives,
    never what it is."""

    kind: t.Literal["credential"] = "credential"

    location: CredentialLocation
