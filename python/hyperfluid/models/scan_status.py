# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScanStatus(StrEnum):
    """Lifecycle of an image scan row (DB `scan_status` ENUM). Mirrors the
    `registry_role` mapping pattern (`sqlx::Type` + `#[sqlx(type_name = ...)]`)."""

    PENDING = "pending"
    RUNNING = "running"
    SUCCEEDED = "succeeded"
    FAILED = "failed"


ScanStatusLiteral: t.TypeAlias = t.Literal["pending", "running", "succeeded", "failed"]
"""The values of :class:`ScanStatus`, which arguments take as plain strings too."""
