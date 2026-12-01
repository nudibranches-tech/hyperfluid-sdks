// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What an organization's usage is split on.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<OrgAiUsageGroupBy>))]
public readonly partial record struct OrgAiUsageGroupBy(string Value) : IStringEnum<OrgAiUsageGroupBy>
{
    /// <summary><c>model</c></summary>
    public static OrgAiUsageGroupBy Model { get; } = new("model");

    /// <summary><c>principal</c></summary>
    public static OrgAiUsageGroupBy Principal { get; } = new("principal");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "model" or "principal";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>model</c></summary>
        public const string Model = "model";

        /// <summary><c>principal</c></summary>
        public const string Principal = "principal";
    }

    static OrgAiUsageGroupBy IStringEnum<OrgAiUsageGroupBy>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator OrgAiUsageGroupBy(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
