# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FileMountSourceInputSecretManagerVariant(BaseModel):
    """Reference to a platform secret by name. Resolved at reconcile time and
    dropped at `mount_path` inside the container."""

    secret_name: str

    type: t.Literal["SecretManager"] = "SecretManager"


class FileMountSourceInputSecretManagerVariantParam(t.TypedDict):
    """The JSON of :class:`FileMountSourceInputSecretManagerVariant` as a dict, keyed by its JSON names: methods take either."""

    secret_name: str

    type: t.Literal["SecretManager"]
