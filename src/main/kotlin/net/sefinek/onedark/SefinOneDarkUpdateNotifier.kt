package net.sefinek.onedark

import com.intellij.ide.BrowserUtil
import com.intellij.ide.util.PropertiesComponent
import com.intellij.notification.NotificationAction
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.extensions.PluginAware
import com.intellij.openapi.extensions.PluginDescriptor
import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.ProjectActivity
import com.intellij.openapi.ui.DialogWrapper
import com.intellij.util.ui.JBUI
import com.intellij.util.ui.UIUtil
import java.awt.Dimension
import javax.swing.Action
import javax.swing.JComponent
import javax.swing.JEditorPane
import javax.swing.JScrollPane

private const val REPOSITORY_URL = "https://github.com/sefinek/sefin-one-dark-theme"
private const val VERSION_PROPERTY = "net.sefinek.one-dark-theme.lastShownVersion"
private const val UPDATES_GROUP_ID = "Sefin One Dark Theme Updates"

class SefinOneDarkUpdateNotifier : ProjectActivity, PluginAware {
    private lateinit var plugin: PluginDescriptor

    override fun setPluginDescriptor(pluginDescriptor: PluginDescriptor) {
        plugin = pluginDescriptor
    }

    override suspend fun execute(project: Project) {
        val currentVersion = plugin.version ?: return
        val properties = PropertiesComponent.getInstance()
        val previousVersion = properties.getValue(VERSION_PROPERTY)

        if (previousVersion == currentVersion) {
            return
        }

        properties.setValue(VERSION_PROPERTY, currentVersion)
        val isFirstInstall = previousVersion == null

        val title = if (isFirstInstall) "Sefin One Dark is ready" else "Sefin One Dark updated to $currentVersion"
        val content =
            if (isFirstInstall) {
                "Thank you for installing the theme. Select it in Settings > Appearance & Behavior > Appearance."
            } else {
                "The theme has been updated from $previousVersion to $currentVersion."
            }

        val changeNotes = if (isFirstInstall) null else plugin.changeNotes

        NotificationGroupManager.getInstance()
            .getNotificationGroup(UPDATES_GROUP_ID)
            .createNotification(title, content, NotificationType.INFORMATION)
            .apply {
                if (!changeNotes.isNullOrBlank()) {
                    addAction(
                        NotificationAction.createSimple("Show changelog") {
                            ChangelogDialog(project, changeNotes).show()
                        },
                    )
                }

                addAction(
                    NotificationAction.createSimple("Open repository") {
                        BrowserUtil.browse(REPOSITORY_URL)
                    },
                )
            }
            .notify(project)
    }

    private class ChangelogDialog(project: Project, private val changeNotes: String) : DialogWrapper(project) {
        init {
            title = "What's New in Sefin One Dark"
            init()
        }

        override fun createCenterPanel(): JComponent =
            JScrollPane(
                JEditorPane("text/html", changeNotes).apply {
                    isEditable = false
                    isOpaque = false
                    font = UIUtil.getLabelFont()
                    foreground = UIUtil.getLabelForeground()
                    border = JBUI.Borders.empty(4, 0)
                    putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, true)
                },
            ).apply {
                preferredSize = Dimension(560, 260)
                border = null
                viewport.isOpaque = false
            }

        override fun createActions(): Array<Action> = arrayOf(okAction)
    }
}
