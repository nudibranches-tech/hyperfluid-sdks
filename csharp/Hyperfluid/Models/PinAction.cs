// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a pin did to an environment: put a release on it, or Return it to an earlier one.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PinAction>))]
public readonly partial record struct PinAction(string Value) : IStringEnum<PinAction>
{
    /// <summary><c>put</c></summary>
    public static PinAction Put { get; } = new("put");

    /// <summary><c>return</c></summary>
    public static PinAction Return { get; } = new("return");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "put" or "return";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>put</c></summary>
        public const string Put = "put";

        /// <summary><c>return</c></summary>
        public const string Return = "return";
    }

    static PinAction IStringEnum<PinAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PinAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
