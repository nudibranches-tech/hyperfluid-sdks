# this file is @generated
from __future__ import annotations

import dataclasses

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
