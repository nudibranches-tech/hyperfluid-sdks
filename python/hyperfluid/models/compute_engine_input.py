# this file is @generated
import typing as t

from ..serialization import StrEnum


class ComputeEngineInput(StrEnum):
    """Compute engine backing the dock. v1 ships `Slurm` only; the enum is the
    extension point for a future engine, mirroring the CRD's `ComputeEngine`."""

    SLURM = "slurm"


ComputeEngineInputLiteral: t.TypeAlias = t.Literal["slurm"]
"""The values of :class:`ComputeEngineInput`, which arguments take as plain strings too."""
