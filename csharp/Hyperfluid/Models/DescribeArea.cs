// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a proposal describes, as the Change's Spec tab filters it (<c>?describe=&lt;area&gt;</c>).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DescribeArea>))]
public readonly partial record struct DescribeArea(string Value) : IStringEnum<DescribeArea>
{
    /// <summary><c>parts</c></summary>
    public static DescribeArea Parts { get; } = new("parts");

    /// <summary><c>data</c></summary>
    public static DescribeArea Data { get; } = new("data");

    /// <summary><c>interfaces</c></summary>
    public static DescribeArea Interfaces { get; } = new("interfaces");

    /// <summary><c>decisions</c></summary>
    public static DescribeArea Decisions { get; } = new("decisions");

    /// <summary><c>screens</c></summary>
    public static DescribeArea Screens { get; } = new("screens");

    /// <summary><c>roles</c></summary>
    public static DescribeArea Roles { get; } = new("roles");

    /// <summary><c>terms</c></summary>
    public static DescribeArea Terms { get; } = new("terms");

    /// <summary><c>rules</c></summary>
    public static DescribeArea Rules { get; } = new("rules");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "parts" or "data" or "interfaces" or "decisions" or "screens" or "roles" or "terms" or "rules";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>parts</c></summary>
        public const string Parts = "parts";

        /// <summary><c>data</c></summary>
        public const string Data = "data";

        /// <summary><c>interfaces</c></summary>
        public const string Interfaces = "interfaces";

        /// <summary><c>decisions</c></summary>
        public const string Decisions = "decisions";

        /// <summary><c>screens</c></summary>
        public const string Screens = "screens";

        /// <summary><c>roles</c></summary>
        public const string Roles = "roles";

        /// <summary><c>terms</c></summary>
        public const string Terms = "terms";

        /// <summary><c>rules</c></summary>
        public const string Rules = "rules";
    }

    static DescribeArea IStringEnum<DescribeArea>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DescribeArea(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
