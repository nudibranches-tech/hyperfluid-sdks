// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<FlinkUpgradeModeDto>))]
public readonly partial record struct FlinkUpgradeModeDto(string Value) : IStringEnum<FlinkUpgradeModeDto>
{
    /// <summary><c>savepoint</c></summary>
    public static FlinkUpgradeModeDto Savepoint { get; } = new("savepoint");

    /// <summary><c>last_state</c></summary>
    public static FlinkUpgradeModeDto LastState { get; } = new("last_state");

    /// <summary><c>stateless</c></summary>
    public static FlinkUpgradeModeDto Stateless { get; } = new("stateless");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "savepoint" or "last_state" or "stateless";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>savepoint</c></summary>
        public const string Savepoint = "savepoint";

        /// <summary><c>last_state</c></summary>
        public const string LastState = "last_state";

        /// <summary><c>stateless</c></summary>
        public const string Stateless = "stateless";
    }

    static FlinkUpgradeModeDto IStringEnum<FlinkUpgradeModeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator FlinkUpgradeModeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
