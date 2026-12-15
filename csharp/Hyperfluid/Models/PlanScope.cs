// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How far a Plan reaches (ADR-0060 D13.3). A contained Plan is made and run in one action ("Build
/// it") by the author; a cross-boundary one is made by the product's architect first, then built.
/// Neither is approved: approvals are the catalog's rules', on the version.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PlanScope>))]
public readonly partial record struct PlanScope(string Value) : IStringEnum<PlanScope>
{
    /// <summary><c>contained</c></summary>
    public static PlanScope Contained { get; } = new("contained");

    /// <summary><c>cross_boundary</c></summary>
    public static PlanScope CrossBoundary { get; } = new("cross_boundary");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "contained" or "cross_boundary";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>contained</c></summary>
        public const string Contained = "contained";

        /// <summary><c>cross_boundary</c></summary>
        public const string CrossBoundary = "cross_boundary";
    }

    static PlanScope IStringEnum<PlanScope>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PlanScope(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
