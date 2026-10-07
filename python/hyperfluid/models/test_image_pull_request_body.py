# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class TestImagePullRequestBody(BaseModel):
    """The `TestImagePullRequestBody` object."""

    image_repository: str
    """Image repository, e.g. `ghcr.io/my-org/my-app`."""

    image_tag: str
    """Image tag, e.g. `1.2.3` or `latest`."""

    image_pull_secret: str | None | Unset = UNSET
    """Optional secret-manager entry name with OCI credentials. Omit for public images."""
