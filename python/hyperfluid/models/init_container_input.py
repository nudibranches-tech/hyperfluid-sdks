# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class InitContainerInput(BaseModel):
    """One init container: runs to completion before the app's main container
    starts."""

    name: str
    """Name: DNS-1123 label, unique within the app, and distinct from the
    app's own container name."""

    args: list[str] | None = None
    """Arguments passed to the entrypoint."""

    command: list[str] | None = None
    """Entrypoint. Overrides the image ENTRYPOINT when non-empty."""

    image_repository: str | None | Unset = UNSET
    """Image repository. Omit along with `image_tag` to run the app's own
    image, the common case for a setup step that reuses the app's own
    binary/CLI."""

    image_tag: str | None | Unset = UNSET
    """Image tag. Must be set together with `image_repository`."""

    inherit_env: bool | None = None
    """Inherit the app's resolved environment (plain + secret-backed).
    Defaults to true."""

    mount_persistence: bool | None = None
    """Mount the app's persistent volumes at their declared paths. Defaults
    to true."""


class _InitContainerInputParamRequired(t.TypedDict):
    name: str
    """Name: DNS-1123 label, unique within the app, and distinct from the
    app's own container name."""


class InitContainerInputParam(_InitContainerInputParamRequired, total=False):
    """The JSON of :class:`InitContainerInput` as a dict, keyed by its JSON names: methods take either."""

    args: list[str]
    """Arguments passed to the entrypoint."""

    command: list[str]
    """Entrypoint. Overrides the image ENTRYPOINT when non-empty."""

    image_repository: str | None
    """Image repository. Omit along with `image_tag` to run the app's own
    image, the common case for a setup step that reuses the app's own
    binary/CLI."""

    image_tag: str | None
    """Image tag. Must be set together with `image_repository`."""

    inherit_env: bool
    """Inherit the app's resolved environment (plain + secret-backed).
    Defaults to true."""

    mount_persistence: bool
    """Mount the app's persistent volumes at their declared paths. Defaults
    to true."""
