// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Git hosting platforms Nextflow's SCM file knows. Serialised lowercase,
/// which is also the spelling Nextflow expects in <c>platform = '…'</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NextflowScmPlatform>))]
public readonly partial record struct NextflowScmPlatform(string Value) : IStringEnum<NextflowScmPlatform>
{
    /// <summary><c>github</c></summary>
    public static NextflowScmPlatform Github { get; } = new("github");

    /// <summary><c>gitlab</c></summary>
    public static NextflowScmPlatform Gitlab { get; } = new("gitlab");

    /// <summary><c>gitea</c></summary>
    public static NextflowScmPlatform Gitea { get; } = new("gitea");

    /// <summary><c>bitbucket</c></summary>
    public static NextflowScmPlatform Bitbucket { get; } = new("bitbucket");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "github" or "gitlab" or "gitea" or "bitbucket";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>github</c></summary>
        public const string Github = "github";

        /// <summary><c>gitlab</c></summary>
        public const string Gitlab = "gitlab";

        /// <summary><c>gitea</c></summary>
        public const string Gitea = "gitea";

        /// <summary><c>bitbucket</c></summary>
        public const string Bitbucket = "bitbucket";
    }

    static NextflowScmPlatform IStringEnum<NextflowScmPlatform>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NextflowScmPlatform(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
