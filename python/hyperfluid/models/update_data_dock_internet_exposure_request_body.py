# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UpdateDataDockInternetExposureRequestBody(BaseModel):
    """The `UpdateDataDockInternetExposureRequestBody` object."""

    expose_to_internet: bool
    """`false` removes the public Trino endpoint: native clients (JDBC, DBeaver,
    the Trino CLI) can no longer connect from outside the platform. Bifrost and
    the platform's own consumers are unaffected. `true` restores it."""


class UpdateDataDockInternetExposureRequestBodyParam(t.TypedDict):
    """The JSON of :class:`UpdateDataDockInternetExposureRequestBody` as a dict, keyed by its JSON names: methods take either."""

    expose_to_internet: bool
    """`false` removes the public Trino endpoint: native clients (JDBC, DBeaver,
    the Trino CLI) can no longer connect from outside the platform. Bifrost and
    the platform's own consumers are unaffected. `true` restores it."""
