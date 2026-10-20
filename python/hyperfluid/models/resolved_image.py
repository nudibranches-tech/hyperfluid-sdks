# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResolvedImage(BaseModel):
    """Image a Git source resolved, after merging the file's `[defaults.image]`."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "pull_secret": "pullSecret",
    }

    repository: str

    digest: str | None = None

    pull_secret: str | None = None
    """Secret Manager name of the `oci_registry_config` secret to pull with."""

    tag: str | None = None
