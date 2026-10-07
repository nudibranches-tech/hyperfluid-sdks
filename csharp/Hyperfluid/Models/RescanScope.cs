// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What an organization-scoped rescan may target. Every scope is bounded by
/// the caller's organization.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RescanScope>))]
public readonly partial record struct RescanScope(string Value) : IStringEnum<RescanScope>
{
    /// <summary><c>digest</c></summary>
    public static RescanScope Digest { get; } = new("digest");

    /// <summary><c>workload</c></summary>
    public static RescanScope Workload { get; } = new("workload");

    /// <summary><c>organization</c></summary>
    public static RescanScope Organization { get; } = new("organization");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "digest" or "workload" or "organization";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>digest</c></summary>
        public const string Digest = "digest";

        /// <summary><c>workload</c></summary>
        public const string Workload = "workload";

        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";
    }

    static RescanScope IStringEnum<RescanScope>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RescanScope(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
