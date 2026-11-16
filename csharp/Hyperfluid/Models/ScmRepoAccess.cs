// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ScmRepoAccess>))]
public readonly partial record struct ScmRepoAccess(string Value) : IStringEnum<ScmRepoAccess>
{
    /// <summary><c>push</c></summary>
    public static ScmRepoAccess Push { get; } = new("push");

    /// <summary><c>read</c></summary>
    public static ScmRepoAccess Read { get; } = new("read");

    /// <summary><c>none</c></summary>
    public static ScmRepoAccess None { get; } = new("none");

    /// <summary><c>unknown</c></summary>
    public static ScmRepoAccess Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "push" or "read" or "none" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>push</c></summary>
        public const string Push = "push";

        /// <summary><c>read</c></summary>
        public const string Read = "read";

        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static ScmRepoAccess IStringEnum<ScmRepoAccess>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ScmRepoAccess(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
