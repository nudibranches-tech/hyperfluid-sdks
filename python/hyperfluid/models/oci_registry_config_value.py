# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .oci_registry_auth import OciRegistryAuth


@dataclasses.dataclass(kw_only=True)
class OciRegistryConfigValue(BaseModel):
    """The `OciRegistryConfigValue` object."""

    auths: dict[str, OciRegistryAuth]
