// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why an approval stopped counting. The approval moves to the record of
/// invalidated approvals; it is never deleted.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InvalidationReason>))]
public readonly partial record struct InvalidationReason(string Value) : IStringEnum<InvalidationReason>
{
    /// <summary><c>eligibility_lost</c></summary>
    public static InvalidationReason EligibilityLost { get; } = new("eligibility_lost");

    /// <summary><c>narrowed</c></summary>
    public static InvalidationReason Narrowed { get; } = new("narrowed");

    /// <summary><c>member_left</c></summary>
    public static InvalidationReason MemberLeft { get; } = new("member_left");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "eligibility_lost" or "narrowed" or "member_left";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>eligibility_lost</c></summary>
        public const string EligibilityLost = "eligibility_lost";

        /// <summary><c>narrowed</c></summary>
        public const string Narrowed = "narrowed";

        /// <summary><c>member_left</c></summary>
        public const string MemberLeft = "member_left";
    }

    static InvalidationReason IStringEnum<InvalidationReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InvalidationReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
