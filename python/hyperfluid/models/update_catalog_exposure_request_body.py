# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .exposed_table_ref import ExposedTableRef, ExposedTableRefParam
    from .exposure_mode import ExposureMode, ExposureModeLiteral


@dataclasses.dataclass(kw_only=True)
class UpdateCatalogExposureRequestBody(BaseModel):
    """The `UpdateCatalogExposureRequestBody` object."""

    exposure_mode: ExposureMode | ExposureModeLiteral

    tables: t.Sequence[ExposedTableRef | ExposedTableRefParam] | None = None
    """Allowlist applied when `exposure_mode` is `selected`; ignored (and
    cleared) when `all`."""


class _UpdateCatalogExposureRequestBodyParamRequired(t.TypedDict):
    exposure_mode: ExposureMode | ExposureModeLiteral


class UpdateCatalogExposureRequestBodyParam(
    _UpdateCatalogExposureRequestBodyParamRequired, total=False
):
    """The JSON of :class:`UpdateCatalogExposureRequestBody` as a dict, keyed by its JSON names: methods take either."""

    tables: t.Sequence[ExposedTableRef | ExposedTableRefParam]
    """Allowlist applied when `exposure_mode` is `selected`; ignored (and
    cleared) when `all`."""
