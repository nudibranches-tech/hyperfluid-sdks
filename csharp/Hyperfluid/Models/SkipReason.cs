// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why an invariant was skipped: never a pass in disguise.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SkipReason>))]
public readonly partial record struct SkipReason(string Value) : IStringEnum<SkipReason>
{
    /// <summary><c>nothing_to_check</c></summary>
    public static SkipReason NothingToCheck { get; } = new("nothing_to_check");

    /// <summary><c>not_checkable_yet</c></summary>
    public static SkipReason NotCheckableYet { get; } = new("not_checkable_yet");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "nothing_to_check" or "not_checkable_yet";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>nothing_to_check</c></summary>
        public const string NothingToCheck = "nothing_to_check";

        /// <summary><c>not_checkable_yet</c></summary>
        public const string NotCheckableYet = "not_checkable_yet";
    }

    static SkipReason IStringEnum<SkipReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SkipReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
