// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Draft dashboards are visible to their author and org editors only;
/// published ones to everyone with read access (issue #2952).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DashboardStatus>))]
public readonly partial record struct DashboardStatus(string Value) : IStringEnum<DashboardStatus>
{
    /// <summary><c>draft</c></summary>
    public static DashboardStatus Draft { get; } = new("draft");

    /// <summary><c>published</c></summary>
    public static DashboardStatus Published { get; } = new("published");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "draft" or "published";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>draft</c></summary>
        public const string Draft = "draft";

        /// <summary><c>published</c></summary>
        public const string Published = "published";
    }

    static DashboardStatus IStringEnum<DashboardStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DashboardStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
