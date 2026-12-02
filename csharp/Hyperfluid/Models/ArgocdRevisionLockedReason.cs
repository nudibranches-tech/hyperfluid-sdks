// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdRevisionLockedReason>))]
public readonly partial record struct ArgocdRevisionLockedReason(string Value) : IStringEnum<ArgocdRevisionLockedReason>
{
    /// <summary><c>multi_source</c></summary>
    public static ArgocdRevisionLockedReason MultiSource { get; } = new("multi_source");

    /// <summary><c>source_hydrator</c></summary>
    public static ArgocdRevisionLockedReason SourceHydrator { get; } = new("source_hydrator");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "multi_source" or "source_hydrator";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>multi_source</c></summary>
        public const string MultiSource = "multi_source";

        /// <summary><c>source_hydrator</c></summary>
        public const string SourceHydrator = "source_hydrator";
    }

    static ArgocdRevisionLockedReason IStringEnum<ArgocdRevisionLockedReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdRevisionLockedReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
