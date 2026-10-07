// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Compute engine backing the dock. v1 ships <c>Slurm</c> only; the enum is the
/// extension point for a future engine, mirroring the CRD's <c>ComputeEngine</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ComputeEngineInput>))]
public readonly partial record struct ComputeEngineInput(string Value) : IStringEnum<ComputeEngineInput>
{
    /// <summary><c>slurm</c></summary>
    public static ComputeEngineInput Slurm { get; } = new("slurm");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "slurm";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>slurm</c></summary>
        public const string Slurm = "slurm";
    }

    static ComputeEngineInput IStringEnum<ComputeEngineInput>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ComputeEngineInput(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
