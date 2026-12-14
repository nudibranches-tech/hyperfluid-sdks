// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why an app is not awake yet.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<WakeWait>))]
public readonly partial record struct WakeWait(string Value) : IStringEnum<WakeWait>
{
    /// <summary><c>server_error</c></summary>
    public static WakeWait ServerError { get; } = new("server_error");

    /// <summary><c>no_answer</c></summary>
    public static WakeWait NoAnswer { get; } = new("no_answer");

    /// <summary><c>unreachable</c></summary>
    public static WakeWait Unreachable { get; } = new("unreachable");

    /// <summary><c>no_address</c></summary>
    public static WakeWait NoAddress { get; } = new("no_address");

    /// <summary><c>unreadable</c></summary>
    public static WakeWait Unreadable { get; } = new("unreadable");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "server_error" or "no_answer" or "unreachable" or "no_address" or "unreadable";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>server_error</c></summary>
        public const string ServerError = "server_error";

        /// <summary><c>no_answer</c></summary>
        public const string NoAnswer = "no_answer";

        /// <summary><c>unreachable</c></summary>
        public const string Unreachable = "unreachable";

        /// <summary><c>no_address</c></summary>
        public const string NoAddress = "no_address";

        /// <summary><c>unreadable</c></summary>
        public const string Unreadable = "unreadable";
    }

    static WakeWait IStringEnum<WakeWait>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator WakeWait(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
