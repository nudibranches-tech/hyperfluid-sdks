# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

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


class _TestImagePullRequestBodyParamRequired(t.TypedDict):
    image_repository: str
    """Image repository, e.g. `ghcr.io/my-org/my-app`."""

    image_tag: str
    """Image tag, e.g. `1.2.3` or `latest`."""


class TestImagePullRequestBodyParam(
    _TestImagePullRequestBodyParamRequired, total=False
):
    """The JSON of :class:`TestImagePullRequestBody` as a dict, keyed by its JSON names: methods take either."""

    image_pull_secret: str | None
    """Optional secret-manager entry name with OCI credentials. Omit for public images."""
