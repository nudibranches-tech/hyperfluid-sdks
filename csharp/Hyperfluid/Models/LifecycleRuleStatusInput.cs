// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether a lifecycle rule runs.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LifecycleRuleStatusInput>))]
public readonly partial record struct LifecycleRuleStatusInput(string Value) : IStringEnum<LifecycleRuleStatusInput>
{
    /// <summary><c>enabled</c></summary>
    public static LifecycleRuleStatusInput Enabled { get; } = new("enabled");

    /// <summary><c>disabled</c></summary>
    public static LifecycleRuleStatusInput Disabled { get; } = new("disabled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "enabled" or "disabled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>enabled</c></summary>
        public const string Enabled = "enabled";

        /// <summary><c>disabled</c></summary>
        public const string Disabled = "disabled";
    }

    static LifecycleRuleStatusInput IStringEnum<LifecycleRuleStatusInput>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LifecycleRuleStatusInput(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
