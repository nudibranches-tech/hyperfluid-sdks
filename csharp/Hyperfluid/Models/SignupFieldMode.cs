// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the signup form asks one of its optional fields.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SignupFieldMode>))]
public readonly partial record struct SignupFieldMode(string Value) : IStringEnum<SignupFieldMode>
{
    /// <summary><c>required</c></summary>
    public static SignupFieldMode Required { get; } = new("required");

    /// <summary><c>optional</c></summary>
    public static SignupFieldMode Optional { get; } = new("optional");

    /// <summary><c>hidden</c></summary>
    public static SignupFieldMode Hidden { get; } = new("hidden");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "required" or "optional" or "hidden";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>required</c></summary>
        public const string Required = "required";

        /// <summary><c>optional</c></summary>
        public const string Optional = "optional";

        /// <summary><c>hidden</c></summary>
        public const string Hidden = "hidden";
    }

    static SignupFieldMode IStringEnum<SignupFieldMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SignupFieldMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
