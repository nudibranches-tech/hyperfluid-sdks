// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What "Preview upgrade" upgrades.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<UpgradeTarget>))]
public readonly partial record struct UpgradeTarget(string Value) : IStringEnum<UpgradeTarget>
{
    /// <summary><c>ui</c></summary>
    public static UpgradeTarget Ui { get; } = new("ui");

    /// <summary><c>template</c></summary>
    public static UpgradeTarget Template { get; } = new("template");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ui" or "template";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ui</c></summary>
        public const string Ui = "ui";

        /// <summary><c>template</c></summary>
        public const string Template = "template";
    }

    static UpgradeTarget IStringEnum<UpgradeTarget>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator UpgradeTarget(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
