// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What became of a channel rule change whose audit row was already written.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VirtualDesktopChannelRulesOutcome>))]
public readonly partial record struct VirtualDesktopChannelRulesOutcome(string Value)
    : IStringEnum<VirtualDesktopChannelRulesOutcome>
{
    /// <summary><c>not_stored</c></summary>
    public static VirtualDesktopChannelRulesOutcome NotStored { get; } = new("not_stored");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "not_stored";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>not_stored</c></summary>
        public const string NotStored = "not_stored";
    }

    static VirtualDesktopChannelRulesOutcome IStringEnum<VirtualDesktopChannelRulesOutcome>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VirtualDesktopChannelRulesOutcome(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
