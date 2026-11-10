# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DetachImageSourceRequest(BaseModel):
    """The `DetachImageSourceRequest` object."""

    image_digest: str | None | Unset = UNSET
    """`sha256:` digest of the image, pulled in preference to the tag."""

    image_pull_secret: str | None | Unset = UNSET
    """Organization OCI registry secret to pull `image_repository` with."""

    image_repository: str | None | Unset = UNSET
    """Image to run instead of the one the source last resolved, sent with
    `image_tag` and/or `image_digest`. Required when the source has not
    resolved an image yet."""

    image_tag: str | None | Unset = UNSET
    """Tag of `image_repository`."""


class DetachImageSourceRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`DetachImageSourceRequest` as a dict, keyed by its JSON names: methods take either."""

    image_digest: str | None
    """`sha256:` digest of the image, pulled in preference to the tag."""

    image_pull_secret: str | None
    """Organization OCI registry secret to pull `image_repository` with."""

    image_repository: str | None
    """Image to run instead of the one the source last resolved, sent with
    `image_tag` and/or `image_digest`. Required when the source has not
    resolved an image yet."""

    image_tag: str | None
    """Tag of `image_repository`."""
