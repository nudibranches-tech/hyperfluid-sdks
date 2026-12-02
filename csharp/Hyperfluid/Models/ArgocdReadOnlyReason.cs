// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdReadOnlyReason>))]
public readonly partial record struct ArgocdReadOnlyReason(string Value) : IStringEnum<ArgocdReadOnlyReason>
{
    /// <summary><c>resources_outside_environment</c></summary>
    public static ArgocdReadOnlyReason ResourcesOutsideEnvironment { get; } = new("resources_outside_environment");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "resources_outside_environment";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>resources_outside_environment</c></summary>
        public const string ResourcesOutsideEnvironment = "resources_outside_environment";
    }

    static ArgocdReadOnlyReason IStringEnum<ArgocdReadOnlyReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdReadOnlyReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
