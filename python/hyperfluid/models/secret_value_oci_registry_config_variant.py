# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .oci_registry_config_value import OciRegistryConfigValue


@dataclasses.dataclass(kw_only=True)
class SecretValueOciRegistryConfigVariant(BaseModel):
    """The `SecretValueOciRegistryConfigVariant` object."""

    type: t.Literal["oci_registry_config"] = "oci_registry_config"

    value: OciRegistryConfigValue
