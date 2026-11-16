// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What was done to a workstation's git credential.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ScmCredentialChangeAction>))]
public readonly partial record struct ScmCredentialChangeAction(string Value) : IStringEnum<ScmCredentialChangeAction>
{
    /// <summary><c>rotate</c></summary>
    public static ScmCredentialChangeAction Rotate { get; } = new("rotate");

    /// <summary><c>replace</c></summary>
    public static ScmCredentialChangeAction Replace { get; } = new("replace");

    /// <summary><c>refresh</c></summary>
    public static ScmCredentialChangeAction Refresh { get; } = new("refresh");

    /// <summary><c>remint</c></summary>
    public static ScmCredentialChangeAction Remint { get; } = new("remint");

    /// <summary><c>restart</c></summary>
    public static ScmCredentialChangeAction Restart { get; } = new("restart");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "rotate" or "replace" or "refresh" or "remint" or "restart";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>rotate</c></summary>
        public const string Rotate = "rotate";

        /// <summary><c>replace</c></summary>
        public const string Replace = "replace";

        /// <summary><c>refresh</c></summary>
        public const string Refresh = "refresh";

        /// <summary><c>remint</c></summary>
        public const string Remint = "remint";

        /// <summary><c>restart</c></summary>
        public const string Restart = "restart";
    }

    static ScmCredentialChangeAction IStringEnum<ScmCredentialChangeAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ScmCredentialChangeAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
