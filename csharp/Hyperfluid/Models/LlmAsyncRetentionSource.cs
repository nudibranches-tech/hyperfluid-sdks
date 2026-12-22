// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where the value in force comes from.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LlmAsyncRetentionSource>))]
public readonly partial record struct LlmAsyncRetentionSource(string Value) : IStringEnum<LlmAsyncRetentionSource>
{
    /// <summary><c>built_in</c></summary>
    public static LlmAsyncRetentionSource BuiltIn { get; } = new("built_in");

    /// <summary><c>platform</c></summary>
    public static LlmAsyncRetentionSource Platform { get; } = new("platform");

    /// <summary><c>organization</c></summary>
    public static LlmAsyncRetentionSource Organization { get; } = new("organization");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "built_in" or "platform" or "organization";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>built_in</c></summary>
        public const string BuiltIn = "built_in";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";

        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";
    }

    static LlmAsyncRetentionSource IStringEnum<LlmAsyncRetentionSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LlmAsyncRetentionSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
