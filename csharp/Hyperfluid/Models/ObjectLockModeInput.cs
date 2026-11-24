// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The two retention modes.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ObjectLockModeInput>))]
public readonly partial record struct ObjectLockModeInput(string Value) : IStringEnum<ObjectLockModeInput>
{
    /// <summary><c>governance</c></summary>
    public static ObjectLockModeInput Governance { get; } = new("governance");

    /// <summary><c>compliance</c></summary>
    public static ObjectLockModeInput Compliance { get; } = new("compliance");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "governance" or "compliance";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>governance</c></summary>
        public const string Governance = "governance";

        /// <summary><c>compliance</c></summary>
        public const string Compliance = "compliance";
    }

    static ObjectLockModeInput IStringEnum<ObjectLockModeInput>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ObjectLockModeInput(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
